SEATA TCC 模式使用总结

1. TCC模式关闭数据源代理

```yaml
seata:
  application-id: ${spring.application.name}
  tx-service-group: my-tx-group
  service:
    vgroup-mapping:
      my-tx-group: default
    grouplist:
      default: 192.168.0.104:8091
    disable-global-transaction: false
  config:
    type: file
  registry:
    type: file
  enable-auto-data-source-proxy: false
```

2. 事务开启方法加上@GlobalTransactional注解
3. TCC接口或者实现类加上@LocalTCC注解
4. TCC接口实现类的preapre方法添加@TwoPhaseBusinessAction并在方法参数使用@BusinessActionContextParam注解传递参数到confirm/cancel阶段 (TwoPhaseBusinessAction 可以加在接口上或者实现类中，但是@BusinessActionContextParam必须要添加在实现类上，否则获取不了参数)
5. confirm/cancel通过BusinessActionContext获取参数,注意参数序列化问题。Long值通过json化传到TC事务协调器之后，后面获取直接（Long)强制转换会出现ClassCastException
6. TCC服务的方法不能加@Transactional注解,会和seata的事务AOP冲突，报错java.lang.NoSuchMethodException
7. seata businessActionContext传递参数源码解析

```markdown
ActionInterceptorHandler 拦截方法调用

1. 进入ActionInterceptorHandler.proceed()
2. getOrCreateActionContextAndResetToArguments() 获取或创建ActionContext
3. doTccActionLogStore 保存上下文信息
   Map<String, Object> applicationContext = Collections.singletonMap(Constants.TCC_ACTION_CONTEXT, context);
   // 转换成json字符串
   String applicationContextStr = JSON.toJSONString(applicationContext);
   try {
   // 注册分支，把json字符串一起提交给TC服务
   Long branchId = DefaultResourceManager.get().branchRegister(BranchType.TCC, actionName, null, xid,
   applicationContextStr, null);
   return String.valueOf(branchId);
   } catch (Throwable t) {
   String msg = String.format("TCC branch Register error, xid: %s", xid);
   LOGGER.error(msg, t);
   throw new FrameworkException(t, msg);
   }
```


集成skywalking
1. 启动skywalking-oap-server
2. 应用启动添加javaagent参数 -javaagent:/path/to/your/skywalking-agent.jar
3. 添加环境变量配置oap服务地址和服务名称：SW_AGENT_COLLECTOR_BACKEND_SERVICES=192.168.0.104:11800;SW_AGENT_NAME=seata-tcc-storage-service