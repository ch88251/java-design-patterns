package com.patterns.visitor.device;

import com.patterns.visitor.DeviceVisitor;


public record Firewall(
    String hostname,
    int activeRules,
    String firmwareVersion
) implements NetworkDevice {

  @Override
  public String getHostname() {
    return hostname;
  }

  @Override
  public void accept(DeviceVisitor visitor) {
    visitor.visit(this);
  }

}
