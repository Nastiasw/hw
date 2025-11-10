package com.sibsutis.devices;

import com.sibsutis.Printable;
import java.util.Objects;

public abstract class Device implements Printable {
    protected int id;
    protected int price;
    protected String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    @Override
    public String sprint() {
        return "Device{" +
                "id=" + id +
                ", price=" + price +
                ", ip='" + (ip != null ? ip : "null") + '\'' +
                ", type='" + getDeviceType() + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Device device = (Device) o;
        return id == device.id && price == device.price && Objects.equals(ip, device.ip);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, price, ip);
    }

    public abstract String getDeviceType();
}
