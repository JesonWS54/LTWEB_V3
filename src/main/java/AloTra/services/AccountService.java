package AloTra.services;

import AloTra.Model.AccountDTO;
import java.util.Optional;

public interface AccountService {

    /**
     * Lấy thông tin tài khoản bằng ID.
     * @param id ID của tài khoản.
     * @return Optional chứa AccountDTO nếu tìm thấy, ngược lại Optional rỗng.
     */
    Optional<AccountDTO> getAccountById(Long id);

    /**
     * Cập nhật thông tin cơ bản (họ tên, số điện thoại) cho tài khoản.
     * @param id ID của tài khoản cần cập nhật.
     * @param fullName Họ tên mới.
     * @param phone Số điện thoại mới.
     * @return AccountDTO đã được cập nhật.
     * @throws RuntimeException Nếu không tìm thấy tài khoản.
     */
    AccountDTO updateAccountInfo(Long id, String fullName, String phone); // Giữ nguyên signature này

    /**
     * Cập nhật URL ảnh đại diện cho tài khoản.
     * @param id ID của tài khoản cần cập nhật.
     * @param avatarUrl URL ảnh đại diện mới từ Cloudinary.
     * @return AccountDTO đã được cập nhật.
     * @throws RuntimeException Nếu không tìm thấy tài khoản.
     */
    AccountDTO updateAccountAvatar(Long id, String avatarUrl); // <-- THÊM DÒNG NÀY
}