package com.patterns.visitor.device;

import com.patterns.visitor.DeviceVisitor;


public interface NetworkDevice {

  String getHostname();
  void accept(DeviceVisitor visitor);
}
