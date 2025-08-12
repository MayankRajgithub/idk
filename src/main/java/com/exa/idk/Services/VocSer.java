package com.exa.idk.Services;

import com.exa.idk.Entity.VocUser;

import java.util.List;

public interface VocSer {
    public String  createvoc(VocUser vocUser);
    public String updatevoc(VocUser vocUser);
    public List<VocUser> getallvoc(VocUser vocUser);
}
