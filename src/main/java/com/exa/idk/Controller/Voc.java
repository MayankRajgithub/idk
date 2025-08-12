package com.exa.idk.Controller;

import com.exa.idk.Entity.VocUser;
import com.exa.idk.Services.VocSer;
import org.springframework.web.bind.annotation.*;

import java.lang.constant.Constable;
import java.util.List;

@RestController
@RequestMapping("/Fr")
public class Voc {

    private VocSer vocSer;

    public Voc(VocSer vocSer) {
        this.vocSer = vocSer;
    }

    @GetMapping
    public List<VocUser> get(VocUser vocUser){
        return vocSer.getallvoc(vocUser);
    }


    @PostMapping
    public String create(@RequestBody  VocUser vocUser){
        return this.vocSer.createvoc(vocUser);
    }

    @PutMapping
    public String update(@RequestBody VocUser vocUser){
        return this.vocSer.updatevoc(vocUser);
    }
}
