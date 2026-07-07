package com.ubl.laundryku.response;

import com.ubl.laundryku.model.Laundry;
import com.google.gson.annotations.SerializedName;
import java.util.List;

public class ResponseLaundry {
    @SerializedName("status")
    private boolean status;
    @SerializedName("message")
    private String message;
    @SerializedName("data")
    private List<Laundry> data;

    public boolean isStatus() { return status; }
    public String getMessage() { return message; }
    public List<Laundry> getData() { return data; }
}