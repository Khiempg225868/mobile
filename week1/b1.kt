import kotlin.math.abs

class PhanSo(var tu: Int = 1, var mau: Int = 1) {

    fun nhap() {
        while (true) {
            print("Nhập tử số: ")
            tu = readln().toInt()
            print("Nhập mẫu số: ")
            mau = readln().toInt()
            if (mau != 0) break
            println("Mẫu số phải khác 0, vui lòng nhập lại.")
        }
    }

    fun inPhanSo() {
        println("$tu/$mau")
    }

    fun toiGian() {
        val ucln = gcd(abs(tu), abs(mau))
        tu /= ucln
        mau /= ucln
        // Đưa mẫu số về dương
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    fun soSanh(ps: PhanSo): Int {
        val a = tu * ps.mau
        val b = mau * ps.tu
        return when {
            a < b -> -1
            a == b -> 0
            else -> 1
        }
    }

    fun cong(ps: PhanSo): PhanSo {
        val tuMoi = tu * ps.mau + mau * ps.tu
        val mauMoi = mau * ps.mau
        val kq = PhanSo(tuMoi, mauMoi)
        kq.toiGian()
        return kq
    }

    private fun gcd(a: Int, b: Int): Int {
        return if (b == 0) a else gcd(b, a % b)
    }
}

fun main() {
    print("Nhập số  lượng phân số: ")
    val n = readln().toInt()
    val arr = Array(n) { PhanSo() }

    // Nhập mảng phân số
    for (i in arr.indices) {
        println("Nhập phân số thứ ${i + 1}:")
        arr[i].nhap()
    }

    // In ra mảng phân số vừa nhập
    println("Các phân số vừa nhập:")
    arr.forEach { it.inPhanSo() }

    // Tối giản các phần tử của mảng và in ra kết quả
    println("Các phân số sau khi tối giản:")
    arr.forEach {
        it.toiGian()
        it.inPhanSo()
    }

    // Tính tổng các phân số và in kết quả
    var tong = arr[0]
    for (i in 1 until n) {
        tong = tong.cong(arr[i])
    }
    println("Tổng các phân số là:")
    tong.inPhanSo()

    // Tìm phân số lớn nhất
    var max = arr[0]
    for (i in 1 until n) {
        if (arr[i].soSanh(max) == 1) {
            max = arr[i]
        }
    }
    println("Phân số lớn nhất là:")
    max.inPhanSo()

    // Sắp xếp mảng theo thứ tự giảm dần và in ra kết quả
    arr.sortWith { a, b -> b.soSanh(a) }
    println("Mảng phân số sau khi sắp xếp giảm dần:")
    arr.forEach { it.inPhanSo() }
}