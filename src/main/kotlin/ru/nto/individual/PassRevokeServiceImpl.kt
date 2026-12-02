package ru.nto.individual

import com.example.pass.dto.PassRevokeDto;
import com.example.pass.entity.Pass;
import com.example.pass.exception.PassNotFoundException;
import com.example.pass.repository.PassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
@Service
@RequiredArgsConstructor
public class PassRevokeServiceImpl implements PassRevokeService {
    private final PassRepository passRepository;
    private final Clock clock;
    @Override
    @Transactional
    public PassRevokeDto revoke(Long passId) {
        Pass pass = passRepository.findById(passId)
                .orElseThrow(() -> new PassNotFoundException(passId));
        if (pass.getRevokedAt() == null) {
            // Truncate to seconds (drop fractional seconds)
            LocalDateTime revokedAt = LocalDateTime.now(clock)
                    .truncatedTo(ChronoUnit.SECONDS);
            pass.setRevokedAt(revokedAt);
            passRepository.save(pass);
        }
        return new PassRevokeDto(pass.getId(), pass.getRevokedAt());
    }
}
