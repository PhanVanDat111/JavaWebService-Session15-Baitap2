# BT2 - Bao mat REST API va CSRF

## Phan 1 - Phan tich logic

### Khac biet giua web session-based va REST API stateless

- Ung dung web truyen thong thuong dang nhap bang session va cookie. Trinh duyet tu dong gui cookie trong moi request, nen request gia mao tu site khac co the loi dung cookie dang ton tai. CSRF duoc dung de chan kieu tan cong nay.
- REST API stateless thuong xac thuc bang token trong header `Authorization`. Trinh duyet khong tu dong gan token header theo co che cookie, nen nguy co CSRF giam rat manh, dac biet voi mobile app.

### Vi sao khong duoc tat CSRF mu quang cho ung dung web truyen thong

Neu app van dung session-cookie ma tat CSRF toan bo, ke tan cong co the loi dung trinh duyet da dang nhap cua nguoi dung de gui lenh POST/PUT/DELETE trai phep. Khi do server chi thay cookie hop le va chap nhan request.

## Phan 2 - Thuc thi

Da cau hinh:

- `POST /api/auth/register` va `POST /api/auth/login` -> `permitAll()`
- cac endpoint `"/api/**"` khac -> `authenticated()`
- tat `formLogin()`
- dat `SessionCreationPolicy.STATELESS`
- bo qua CSRF cho `"/api/**"` de phu hop luong REST API

De test nhanh endpoint bao ve, co the dung Basic Auth voi:

- `mobile-user / password`
