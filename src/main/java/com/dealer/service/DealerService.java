package com.dealer.service;

import com.dealer.entity.Dealer;
import com.dealer.repository.DealerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DealerService {
    
    @Autowired
    private DealerRepository dealerRepository;
    
    public List<Dealer> getAllDealers() {
        return dealerRepository.findAll();
    }
    
    public Optional<Dealer> getDealerById(Long id) {
        return dealerRepository.findById(id);
    }
    
    public Dealer createDealer(Dealer dealer) {
        return dealerRepository.save(dealer);
    }
    
    public Dealer updateDealer(Long id, Dealer dealer) {
        dealer.setId(id);
        return dealerRepository.save(dealer);
    }
    
    public void deleteDealer(Long id) {
        dealerRepository.deleteById(id);
    }
}