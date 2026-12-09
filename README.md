# Lab03-FizzBuzz-Team

โปรเจกต์กลุ่มวิชา Software Engineering สำหรับฝึกใช้ Git และทำงานร่วมกันบน GitHub
ทีมพัฒนาโปรแกรม FizzBuzz สำหรับตัวเลข 1–100 ด้วย Java โดยเขียนเทสต์ด้วย JUnit ตามแนวทาง TDD

## สิ่งที่ต้องมี

- JDK 17 ขึ้นไป
- Apache Maven

## วิธีรันเทสต์

เปิด Terminal ที่โฟลเดอร์หลักของ repository แล้วรัน

```bash
mvn -f Project/pom.xml test
```

ตอนนี้มีเทสต์ Buzz 4 กรณี โดย `5`, `10` และ `15` ต้องหาร 5 ลงตัว ส่วน `7` ต้องหาร 5 ไม่ลงตัว เมื่อเทสต์ผ่านทั้งหมด Maven จะแสดง `BUILD SUCCESS`