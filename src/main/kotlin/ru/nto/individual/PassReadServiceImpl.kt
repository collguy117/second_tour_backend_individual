package ru.nto.individual

import com.example.pass.dto.PassDetailsDto;
import com.example.pass.dto.VisitorDto;
import com.example.pass.entity.Pass;
import com.example.pass.entity.Visitor;
import com.example.pass.exception.PassNotFoundException;
import com.example.pass.repository.PassRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PassReadServiceImpl implements PassReadService {
    private final PassRepository passRepository;
    @Override
    public PassDetailsDto getById(Long passId) {
        Pass pass = passRepository.findById(passId)
                .orElseThrow(() -> new PassNotFoundException(passId));
        Visitor visitor = pass.getVisitor();
        VisitorDto visitorDto = new VisitorDto(
                visitor.getId(),
                visitor.getFullName(),
                visitor.getOrganization()
        );
        return new PassDetailsDto(
                pass.getId(),
                pass.getQrCode(),
                pass.getValidFrom(),
                pass.getValidTo(),
                pass.getMaxEntries(),
                pass.getRevokedAt(),
                visitorDto
        );
    }
}
