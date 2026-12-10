package com.patterns.visitor;

import com.patterns.visitor.device.*;


public interface DeviceVisitor {

  void visit(Server server);
  void visit(Router router);
  void visit(Firewall firewall);

}
