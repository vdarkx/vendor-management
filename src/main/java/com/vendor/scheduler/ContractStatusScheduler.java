package com.vendor.scheduler;

import com.vendor.entity.Contract;
import com.vendor.entity.enums.ContractStatus;
import com.vendor.repository.ContractRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Component
@Slf4j
@RequiredArgsConstructor
public class ContractStatusScheduler {
    private final ContractRepository contractRepository;

    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void updateContractLifecycleStatuses() {
        LocalDate today = LocalDate.now();
        LocalDate thirtyDaysLater = today.plusDays(30);

        List<Contract> expiring = contractRepository.findByEndDateBetweenAndStatus(today, thirtyDaysLater, ContractStatus.ACTIVE);
        for (Contract contract : expiring) {
            contract.setStatus(ContractStatus.EXPIRING);
            log.info("Reminder: Contract {} is expiring on {}", contract.getContractNumber(), contract.getEndDate());
        }
        contractRepository.saveAll(expiring);

        List<Contract> expired = contractRepository.findByEndDateBeforeAndStatusNot(today, ContractStatus.EXPIRED);
        for (Contract contract : expired) {
            if (contract.getStatus() != ContractStatus.TERMINATED) {
                contract.setStatus(ContractStatus.EXPIRED);
            }
        }
        contractRepository.saveAll(expired);
    }
}
