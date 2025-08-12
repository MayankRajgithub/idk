package com.exa.idk.Services;

import com.exa.idk.Entity.VocUser;
import com.exa.idk.Repository.VocRepo;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class Impl implements VocSer{

    VocRepo vocRepo;

    public Impl(VocRepo vocRepo) {
        this.vocRepo = vocRepo;
    }

    @Override
    public String createvoc(VocUser vocUser) {
        vocRepo.save(vocUser);
        return "sucess";
    }

    @Override
    public String updatevoc(VocUser vocUser) {
         vocRepo.save(vocUser);
         return "sucess";
    }

    @Override
    public List<VocUser> getallvoc(VocUser vocUser) {
        return vocRepo.findAll();
    }
}
