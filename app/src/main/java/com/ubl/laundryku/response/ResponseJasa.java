package com.ubl.laundryku.response;

import com.ubl.laundryku.model.Jasa;
import java.util.List;

public class ResponseJasa {
    private boolean status;
    private List<Jasa> data;

    public boolean isStatus() { return status; }
    public List<Jasa> getData() { return data; }
}