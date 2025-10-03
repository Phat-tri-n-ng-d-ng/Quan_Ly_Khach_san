package entity;

import java.time.LocalDateTime;
import java.util.Objects;

import enums.ChucVuNhanVien;

public class NhanVien {
	private String maNV;
    private String tenNV;
    private LocalDateTime ngaySinh;
    private String sdt;
    private boolean gioiTinh;
    private String email;
    private ChucVuNhanVien chucVu;
    private TaiKhoang taiKhoan;
	public String getMaNV() {
		return maNV;
	}
	public String getTenNV() {
		return tenNV;
	}
	public void setTenNV(String tenNV) {
		this.tenNV = tenNV;
	}
	public LocalDateTime getNgaySinh() {
		return ngaySinh;
	}
	public void setNgaySinh(LocalDateTime ngaySinh) {
		this.ngaySinh = ngaySinh;
	}
	public String getSdt() {
		return sdt;
	}
	public void setSdt(String sdt) {
		this.sdt = sdt;
	}
	public boolean isGioiTinh() {
		return gioiTinh;
	}
	public void setGioiTinh(boolean gioiTinh) {
		this.gioiTinh = gioiTinh;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public ChucVuNhanVien getChucVu() {
		return chucVu;
	}
	public void setChucVu(ChucVuNhanVien chucVu) {
		this.chucVu = chucVu;
	}
	public TaiKhoang getTaiKhoan() {
		return taiKhoan;
	}
	public void setTaiKhoan(TaiKhoang taiKhoan) {
		this.taiKhoan = taiKhoan;
	}
	public NhanVien(String maNV, String tenNV, LocalDateTime ngaySinh, String sdt, boolean gioiTinh, String email,
			ChucVuNhanVien chucVu, TaiKhoang taiKhoan) {
		this.maNV = maNV;
		this.tenNV = tenNV;
		this.ngaySinh = ngaySinh;
		this.sdt = sdt;
		this.gioiTinh = gioiTinh;
		this.email = email;
		this.chucVu = chucVu;
		this.taiKhoan = taiKhoan;
	}
	@Override
	public int hashCode() {
		return Objects.hash(maNV);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		NhanVien other = (NhanVien) obj;
		return Objects.equals(maNV, other.maNV);
	}
}
