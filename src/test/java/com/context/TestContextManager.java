package com.context;

public class TestContextManager {
//	private static final ThreadLocal<TestContext> CONTEXT = ThreadLocal.withInitial(TestContext::new);
//
//	public static TestContext getContext() {
//
//		return CONTEXT.get();
//	}
	
	
	  private static ThreadLocal<TestContext> context =
	            new ThreadLocal<>();

	    public static TestContext getContext() {

	        if(context.get() == null) {

	            context.set(
	                    new TestContext());
	        }

	        return context.get();
	    }
}