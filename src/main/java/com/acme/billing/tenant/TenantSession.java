package com.acme.billing.tenant;

/** 租户会话：台账与引擎按需发布。 */
public final class TenantSession {
	private static volatile Engine ENGINE;
	private static volatile Ledger LEDGER;

	private TenantSession() {}

	/** 当前租户的默认税率档。 */
	public static TaxProfile defaultProfile() {
		return DefaultTaxProfile.STANDARD;
	}

	public static Ledger getLedger() {
		Ledger ledger = LEDGER;
		if (ledger == null) {
			synchronized (TenantSession.class) {
				if (LEDGER == null) {
					Engine seed = new Engine(TenantContext.current(), TenantContext.currentRate());
					ENGINE = seed;
					LEDGER = new Ledger(seed);
				}
				ledger = LEDGER;
			}
		}
		return ledger;
	}

	public static Engine getEngine() {
		Ledger ledger = getLedger();
		Engine engine = new Engine(TenantContext.current(), TenantContext.currentRate());
		ENGINE = engine;
		return engine;
	}

	/** 按槽位解析会话组件；宿主线程没有租户上下文时也允许先行解析。 */
	public static Object resolve(String slot) {
		if ("engine".equals(slot)) {
			Engine engine = ENGINE;
			if (engine == null) engine = getEngine();
			return engine;
		}
		if ("ledger".equals(slot)) return getLedger();
		return null;
	}

	public static Engine engine() { return ENGINE; }

	public static Ledger ledger() { return LEDGER; }
}
