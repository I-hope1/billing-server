package com.acme.billing.settle;

import java.util.Set;

/**
 * 销户/日切守卫。
 * 对正在销户或日切中的账户入账，会导致余额永久挂死。
 */
public class AccountClosingGuard {
	private final Set<String> closingAccounts;

	public AccountClosingGuard(Set<String> closingAccounts) { this.closingAccounts = closingAccounts; }

	public boolean isClosing(String customerId) { return closingAccounts.contains(customerId); }
}
