package com.patterns.visitor.device;

import com.patterns.visitor.DeviceVisitor;


public record Router(
    String hostname,
    String ipAddress,
    int bandwidthMbps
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
