# PHÂN TÍCH LOGIC - IT211_Ss11_Ls1

## 1. Lỗi khi cân nặng là số lẻ

Theo nghiệp vụ, mỗi kg tiếp theo hoặc phần lẻ của kg đều phải tính thêm 10.000 VND.

Ví dụ:
- 1.5kg phải tính là:
    - 1kg đầu = 50.000
    - 0.5kg lẻ tiếp theo được làm tròn lên thành 1kg = 10.000
    - Tổng phí cân nặng = 60.000

Nhưng code cũ dùng:

```java
Math.floor(weightKg - 1)