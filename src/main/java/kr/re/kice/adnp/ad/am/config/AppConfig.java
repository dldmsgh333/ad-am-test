//package kr.re.kice.adnp.ad.am.config;
//
//import org.egovframe.rte.fdl.cmmn.trace.LeaveaTrace;
//import org.egovframe.rte.fdl.cmmn.trace.handler.DefaultTraceHandler;
//import org.egovframe.rte.fdl.cmmn.trace.handler.TraceHandler;
//import org.egovframe.rte.fdl.cmmn.trace.manager.DefaultTraceHandleManager;
//import org.egovframe.rte.fdl.cmmn.trace.manager.TraceHandlerService;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.util.AntPathMatcher;
//
///**
// * 업무서비스 Configuration
// *
// * <p>상세 설명: Application Bean Configuration 시작점
// *
// * <p>수정 이력:
// * <pre>
// *    수정일       수정자        수정내용
// *    ----------- -----------  --------------------
// *    2025-06-19    신덕진         최초 생성
// * </pre>
// *
// * @author 응용공통 신덕진
// * @version 1.0
// * @since 2025-06-19
// **/
//@Configuration
//public class AppConfig {
//
//	@Bean (name = "antPathMater")
//	public AntPathMatcher antPathMater() {
//		return new AntPathMatcher();
//	}
//
//	@Bean (name = "defaultTraceHandler")
//	public DefaultTraceHandler defaultTraceHandler() {
//		return new DefaultTraceHandler();
//	}
//
//	@Bean (name = "traceHandlerService")
//	public DefaultTraceHandleManager defaultTraceHandleManager(AntPathMatcher antPathMater,
//    DefaultTraceHandler defaultTraceHandler) {
//		DefaultTraceHandleManager defaultTraceHandleManager = new DefaultTraceHandleManager();
//		defaultTraceHandleManager.setReqExpMatcher(antPathMater);
//		defaultTraceHandleManager.setPatterns(new String[] {"*"});
//		defaultTraceHandleManager.setHandlers(new TraceHandler[] {defaultTraceHandler});
//
//		return defaultTraceHandleManager;
//	}
//
//	@Bean (name = "leaveaTrace")
//	public LeaveaTrace leaveaTrace(DefaultTraceHandleManager defaultTraceHandleManager) {
//		LeaveaTrace leaveaTrace = new LeaveaTrace();
//
//		leaveaTrace.setTraceHandlerServices(new TraceHandlerService[] {defaultTraceHandleManager});
//
//		return leaveaTrace;
//	}
//
//}
