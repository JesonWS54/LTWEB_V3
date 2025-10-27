package AloTra.services.impl;

import AloTra.Model.AccountDTO;
import AloTra.entity.Account;
import AloTra.repository.AccountRepository;
import AloTra.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.sql.Timestamp; // Import Timestamp
import java.time.ZoneId; // Import ZoneId
import java.util.Optional;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public Optional<AccountDTO> getAccountById(Long id) {
        return accountRepository.findById(id).map(this::convertToDTO);
    }

    @Override
    @Transactional // Đảm bảo việc cập nhật là một transaction
    public AccountDTO updateAccountInfo(Long id, String fullName, String phone) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tài khoản với ID: " + id));

        // Cập nhật các trường
        account.setFullName(fullName);
        account.setPhone(phone);
        // Cập nhật thời gian updatedAt
        account.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

        Account savedAccount = accountRepository.save(account);
        return convertToDTO(savedAccount);
    }

    // --- THÊM PHƯƠNG THỨC MỚI ---
    @Override
    @Transactional
    public AccountDTO updateAccountAvatar(Long id, String avatarUrl) {
         Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy tài khoản với ID: " + id));

        account.setAvatarUrl(avatarUrl);
        // Cập nhật thời gian updatedAt
        account.setUpdatedAt(new Timestamp(System.currentTimeMillis()));

        Account savedAccount = accountRepository.save(account);
        return convertToDTO(savedAccount);
    }
    // --- KẾT THÚC PHẦN THÊM MỚI ---


    // Hàm tiện ích để chuyển đổi Entity sang DTO
    private AccountDTO convertToDTO(Account account) {
        AccountDTO dto = new AccountDTO();
        dto.setId(account.getId());
        dto.setUsername(account.getUsername());
        dto.setEmail(account.getEmail());
        dto.setFullName(account.getFullName());
        dto.setPhone(account.getPhone());
        dto.setAvatarUrl(account.getAvatarUrl());
        dto.setRole(account.getRole());
        dto.setIsActive(account.getIsActive());
        dto.setIsLocked(account.getIsLocked());
        // Chuyển đổi Timestamp sang LocalDateTime (nếu cần, null-safe)
        if (account.getCreatedAt() != null) {
            dto.setCreatedAt(account.getCreatedAt().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        }
         if (account.getUpdatedAt() != null) {
            dto.setUpdatedAt(account.getUpdatedAt().toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime());
        }
        return dto;
    }
}