package com.example.blooddonor.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.blooddonor.model.Donor;
import com.example.blooddonor.repository.DonorRepository;

@Service
public class DonorService {

    @Autowired
    private DonorRepository repository;

    public List<Donor> getAllDonors(){
        return repository.findAll();
    }

    public void saveDonor(Donor donor){

        if(donor.getId()==null){
            Long maxId = repository.getMaxId();
            donor.setId(maxId + 1);
        }

        repository.save(donor);
    }

    public void deleteDonor(Long id){
        repository.deleteById(id);
    }

    public Donor getDonorById(Long id){
        return repository.findById(id).orElse(null);
    }

    public List<Donor> searchDonors(String keyword){

        if(keyword != null){
            return repository.searchDonors(keyword);
        }

        return repository.findAll();
    }

    public List<Object[]> bloodGroupStats(){
        return repository.countByBloodGroup();
    }

}