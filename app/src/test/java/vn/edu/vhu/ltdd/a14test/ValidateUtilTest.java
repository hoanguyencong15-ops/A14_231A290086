package vn.edu.vhu.ltdd.a14test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ValidateUtilTest {

    @Test
    public void maSv_dungMuoiChuSo_hopLe() {
        assertNull(ValidateUtil.kiemTraMaSv("2311290086"));
    }

    @Test
    public void maSv_coKhoangTrangHaiDau_vanHopLe() {
        assertNull(ValidateUtil.kiemTraMaSv("  2311290086  "));
    }

    @Test
    public void maSv_thieuMotChuSo_baoLoiDoDai() {
        assertEquals("Mã sinh viên phải có đúng 10 chữ số",
                ValidateUtil.kiemTraMaSv("231129008"));
    }

    @Test
    public void maSv_coChuCai_baoLoiKyTu() {
        assertEquals("Mã sinh viên chỉ gồm chữ số",
                ValidateUtil.kiemTraMaSv("231A290086"));
    }

    @Test
    public void maSv_rong_baoLoi() {
        assertEquals("Chưa nhập mã sinh viên", ValidateUtil.kiemTraMaSv("   "));
    }

    @Test
    public void hoTen_hopLe_traVeNull() {
        assertNull(ValidateUtil.kiemTraHoTen("Nguyễn Công Hòa"));
    }

    @Test
    public void hoTen_motTu_baoLoi() {
        assertEquals("Họ tên phải có ít nhất hai từ",
                ValidateUtil.kiemTraHoTen("Hòa"));
    }

    @Test
    public void hoTen_chuaSo_baoLoi() {
        assertEquals("Họ tên không được chứa chữ số",
                ValidateUtil.kiemTraHoTen("Nguyễn Văn 2"));
    }

    @Test
    public void email_trong_hopLe() {
        assertNull(ValidateUtil.kiemTraEmail("   "));
    }

    @Test
    public void email_hopLe_traVeNull() {
        assertNull(ValidateUtil.kiemTraEmail("hoa@vhu.edu.vn"));
    }

    @Test
    public void email_thieuAt_baoLoi() {
        assertEquals("Email phải có ký tự @",
                ValidateUtil.kiemTraEmail("hoa.vhu.edu.vn"));
    }

    @Test
    public void email_haiAt_baoLoi() {
        assertEquals("Email chỉ được có một ký tự @",
                ValidateUtil.kiemTraEmail("a@b@vhu.edu.vn"));
    }

    @Test
    public void diem_hopLe_traVeNull() {
        assertNull(ValidateUtil.kiemTraDiem("8.5"));
    }

    @Test
    public void diem_dauPhayThapPhan_hopLe() {
        assertNull(ValidateUtil.kiemTraDiem("7,25"));
    }

    @Test
    public void diem_saiKieu_baoLoi() {
        assertEquals("Điểm phải là số", ValidateUtil.kiemTraDiem("tám"));
    }

    @Test
    public void diem_ngoaiKhoang_baoLoi() {
        assertEquals("Điểm phải trong khoảng 0-10", ValidateUtil.kiemTraDiem("11"));
        assertEquals("Điểm phải trong khoảng 0-10", ValidateUtil.kiemTraDiem("-1"));
    }
}
