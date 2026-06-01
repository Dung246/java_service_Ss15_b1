tài khoản 'user' (giả sử có, nhưng không phải ADMIN) vẫn có thể truy cập được '/admin/orders' 
sau khi đăng nhập vì: 

Trong cấu trúc hiện tại :
".authorizeHttpRequests(authorize -> authorize
 .requestMatchers("/").permitAll()
 .anyRequest().authenticated()
)"  thì dấu "/" làm ai cũng truy cập được vào "/admin" và anyRequest().authenticated() làm mọi URl còn lại 
chỉ cần đăng nhập.  Vì không có validate requestMatches vs gán role admin nên user sẽ luôn đăng nhập thành công


Nguyên nhân gốc rễ thì do hệ tống chỉ check đã đăng nhập hay chưa  mà không gán quyền nên user vào đc 
trang admin


