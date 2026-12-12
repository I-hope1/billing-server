package com.acme.billing.app;

import com.acme.billing.audit.AuditGateway;
import com.acme.billing.audit.AuditHandler;
import com.acme.billing.config.PolicySet;
import com.acme.billing.config.PolicySetRegistry;
import com.acme.billing.config.TaxTable;
import com.acme.billing.config.TermConfig;
import com.acme.billing.domain.Invoice;
import com.acme.billing.domain.InvoiceLine;
import com.acme.billing.domain.SettlementPeriod;
import com.acme.billing.repo.InMemoryInvoiceRepository;
import com.acme.billing.report.DescriptionBuilder;
import com.acme.billing.report.ReportService;
import com.acme.billing.rule.RuleRegistry;
import com.acme.billing.rule.SettlementRule;
import com.acme.billing.service.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/** 演示：导入 → 校验 → 结算 → 分摊。 */
public final class App {
	public static void main(String[] args) {
		InMemoryInvoiceRepository repo     = new InMemoryInvoiceRepository();
		InvoiceImporter          importer = new InvoiceImporter();

		importer.beginBatch(LocalDate.of(2026, 7, 10));
		repo.save(importer.importInvoice("INV-001", "C-09",
		 "服务费|2|10000\n运维费|1|5000"));

		importer.beginBatch(LocalDate.of(2026, 7, 20));
		repo.save(importer.importInvoice("INV-002", "C-01", "许可费|1|19900"));
		importer.beginBatch(LocalDate.of(2026, 7, 25));
		repo.save(importer.importInvoice("INV-003", "C-03", "培训费|3|3300"));

		System.out.println("账单导入完成：" + repo.findAll().size() + " 张");

		PolicySet tenantPolicies = new PolicySet();
		tenantPolicies.add("late-fee", new FeePolicy(0.002));
		SettlementService settlement = new SettlementService(repo).withPolicySet(tenantPolicies);
		SettlementPeriod  july       = new SettlementPeriod("2026-07",
		 LocalDate.of(2026, 7, 1), LocalDate.of(2026, 7, 31));

		SettlementResult result = settlement.settle(july);
		System.out.println("期间 " + result.period().id() + "：入账 " + result.settled().size()
		 + " 张，金额 " + result.settledAmountCents() + " 分");
		for (Invoice invoice : result.settled()) {
			System.out.println("  " + invoice.id() + " → 预算槽位 " + settlement.slotOf(invoice.id()));
		}

		System.out.println("期间矩阵合计：" + new ReportService(repo).build(july).total() + " 分");
		Invoice rateProbe = new Invoice("RATE-PROBE", "C-00", LocalDate.of(2026, 6, 1),
		 List.of(new InvoiceLine("探针", 1, 10000)));
		long expectedFee = tenantPolicies.lookup("late-fee").feeCents(rateProbe, LocalDate.of(2026, 7, 11));
		long actualFee = PolicySetRegistry.active().lookup("late-fee").feeCents(rateProbe, LocalDate.of(2026, 7, 11));
		System.out.println("租户滞纳金费率：期望 " + expectedFee + " 分，实际 " + actualFee + " 分");
		System.out.println("标准税率：" + TaxTable.rateOf("standard"));
		System.out.println("摘要：" + new SummaryService().describe(repo.findById("INV-001")));
		SettlementRule rule = RuleRegistry.lookup("severe-overdue");
		System.out.println("合规规则：" + (rule == null ? "未注册" : rule.name()));
		System.out.println("宽限期：" + new TermConfig().graceDaysOrDefault() + " 天");

		List<InvoiceLine> lines = List.of(
		 new InvoiceLine("A", 1, 333),
		 new InvoiceLine("B", 1, 333),
		 new InvoiceLine("C", 1, 334));
		long[] shares = DiscountAllocator.allocate(100, lines);
		System.out.println("优惠分摊（100 分）：" + Arrays.toString(shares));
		System.out.println("批次摘要：" + DescriptionBuilder.describeBatch(result.settled()));

	}
}
