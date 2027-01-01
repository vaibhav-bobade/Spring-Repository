package com.vaibhav.springcore2.BeanScopes;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")  //only one instance per Bean Definition
public class UserService {

}
