package com.acme.billing.report;

import java.util.function.Predicate;
import java.util.function.Supplier;

/** 过滤条件：输入源和匹配规则分开，匹配结果按输入是否变化触发更新。 */
public class FilterCondition implements Predicate<ReportRow> {
	private final Supplier<Object>     provider;
	private final Predicate<ReportRow> matcher;
	private       Object               last;

	public FilterCondition(Supplier<Object> provider, Predicate<ReportRow> matcher) {
		this.provider = provider;
		this.matcher  = matcher;
	}

	public boolean needUpdate() {
		return provider.get() != last;
	}

	@Override
	public boolean test(ReportRow row) {
		last = provider.get();
		return matcher.test(row);
	}
}
