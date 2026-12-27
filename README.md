# A14 - Gỡ lỗi, kiểm thử & đóng gói ứng dụng

- Sinh viên: Nguyễn Công Hòa - MSSV 231A290086 - Lớp 231A290086
- Môn: Lập trình trên các thiết bị di động (INT4211) - Trường Đại học Văn Hiến
- Công nghệ: Java, JUnit 4, Gradle, Android SDK 37

## Chức năng
- App Quản lý sinh viên (kế thừa A13) kèm lớp logic thuần `DiemUtil`, `ValidateUtil`.
- 27 unit test JUnit trong `app/src/test/java`: trung bình trọng số, xếp loại, kiểm tra mã SV, họ tên, email, điểm.
- Cấu hình `signingConfig` với keystore `a14-release.jks`, build APK release đã ký.

## Cách chạy
- Kiểm thử: `./gradlew testDebugUnitTest`.
- Bản release đã ký: `apk/app-release.apk` (hoặc `./gradlew assembleRelease`).
