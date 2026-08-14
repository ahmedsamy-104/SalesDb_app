# salesdb-app — Task 6

## قبل التشغيل

1. تأكد إن SQL Server شغال وإن `SalesDB` وجدول `sales.Customer` موجودين (Tasks 2–4).
2. حط الـ credentials كـ environment variables (متكتبهاش في أي ملف):

### Windows — PowerShell
```powershell
$env:DB_USERNAME="app_reader"
$env:DB_PASSWORD="SalesDb123"
```

### Windows — cmd
```cmd
set DB_USERNAME=app_reader
set DB_PASSWORD=SalesDb123
```

### macOS / Linux — bash
```bash
export DB_USERNAME=app_reader
export DB_PASSWORD=SalesDb123
```

⚠️ لازم تشغّل التطبيق من **نفس** الترمينال اللي عملتله export/set، أو تظبط الـ environment variables في Run Configuration بتاع الـ IDE.

## التشغيل

```bash
mvn spring-boot:run
```

أو من الـ IDE: شغّل `SalesdbAppApplication.java` مباشرة (بعد ما تتأكد إن الـ env vars متظبطة في الـ Run Configuration).

## الاختبار

بعد ما يشتغل (هيسمع على port 8080):

```
http://localhost:8080/customers
```

المفروض يرجعلك JSON فيه الـ 3 أسامي (sara_ahmed, omar_khaled, ليلى_محمود) من غير أي PasswordHash.

## ملاحظات

- `spring.jpa.hibernate.ddl-auto=none` — Hibernate ممنوع يغيّر الـ schema خالص.
- `spring.jpa.show-sql=true` — هتشوف الـ SQL الحقيقي اللي بيتبعت للسيرفر في الـ console.
- الـ connection pool (HikariCP) مظبوط يدوي: `maximum-pool-size=5`, `connection-timeout=30000`ms.
  الـ defaults الافتراضية كانت هتبقى: pool size = 10, timeout = 30000ms.
- الجدول موجود جوه schema اسمه `sales` مش `dbo` — ده متسجل صراحة في الـ `@Table(schema="sales")` في `Customer.java`.
