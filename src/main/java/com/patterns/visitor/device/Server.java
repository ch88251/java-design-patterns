package com.patterns.visitor.device;

import com.patterns.visitor.DeviceVisitor;


public record Server(
    String hostname,
    int cpuCores,
    int memoryGb,
    String operatingSystem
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
