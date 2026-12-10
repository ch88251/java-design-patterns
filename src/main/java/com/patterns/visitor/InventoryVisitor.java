package com.patterns.visitor;

import com.patterns.visitor.device.*;

public class InventoryVisitor implements DeviceVisitor {

  @Override
  public void visit(Server server) {
    System.out.printf(
        "SERVER: %s | CPU: %d cores | RAM: %d GB | OS: %s%n",
        server.hostname(),
        server.cpuCores(),
        server.memoryGb(),
        server.operatingSystem()
    );
  }

  @Override
  public void visit(Router router) {
    System.out.printf(
        "ROUTER: %s | IP: %s | Bandwidth: %d Mbps%n",
        router.hostname(),
        router.ipAddress(),
        router.bandwidthMbps()
    );
  }

  @Override
  public void visit(Firewall firewall) {
    System.out.printf(
        "FIREWALL: %s | Rules: %d | Firmware: %s%n",
        firewall.hostname(),
        firewall.activeRules(),
        firewall.firmwareVersion()
    );
  }

}
