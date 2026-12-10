package com.patterns.visitor;

import java.util.List;

import com.patterns.visitor.device.Server;
import com.patterns.visitor.device.Router;
import com.patterns.visitor.device.Firewall;
import com.patterns.visitor.device.NetworkDevice;

public class Main {

  public static void main(String[] args) {
    List<NetworkDevice> devices = List.of(
        new Server("server-01", 16, 64, "RHEL 9"),
        new Server("server-02", 8, 32, "Ubuntu 24.04"),
        new Router("router-01", "192.168.1.1", 1000),
        new Firewall("firewall-01", 250, "2.1.0")
    );

    DeviceVisitor inventoryVisitor = new InventoryVisitor();

    devices.forEach(device -> device.accept(inventoryVisitor));

  }

}
