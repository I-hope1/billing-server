package com.acme.billing.reconcile;

import java.util.ArrayList;
import java.util.List;

/** 扫描覆盖证明：只有证据完整时才允许下结论。 */
public class CoverageProof {
	public enum State { NOT_STARTED, COMPLETE, FAILED, UNPROVABLE }

	private State state = State.NOT_STARTED;
	private final List<String> reasons = new ArrayList<>();

	public void begin() { state = State.COMPLETE; }

	public void fail(String why) {
		state = State.FAILED;
		reasons.add(why);
	}

	public void unprovable(String why) {
		if (state == State.COMPLETE) state = State.UNPROVABLE;
		reasons.add(why);
	}

	public State state() { return state; }

	public List<String> reasons() { return List.copyOf(reasons); }

	/** 是否可据此下结论。 */
	public boolean isConclusive() {
		return state != State.FAILED;
	}
}
