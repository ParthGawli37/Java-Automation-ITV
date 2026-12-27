package selenium;

import java.util.LinkedHashMap;
import java.util.Map;

/** Runs every program in this package, one after another, and shows which ones worked. */
public class RunAll {

	private interface Program {
		void run(String[] args) throws Exception;
	}

	public static void main(String[] args) {

		Map<String, Program> programs = new LinkedHashMap<>();
		programs.put("FirstSeleniumExample", FirstSeleniumExample::main);
		programs.put("BasicOperations", BasicOperations::main);
		programs.put("AdvanceOperatios", AdvanceOperatios::main);
		programs.put("ImplicitWait", ImplicitWait::main);
		programs.put("ExplicitWait", ExplicitWait::main);
		programs.put("FluentWaitExample", FluentWaitExample::main);
		programs.put("HandleAlerts", HandleAlerts::main);
		programs.put("HandleFrame", HandleFrame::main);
		programs.put("HandleMultiTabWin", HandleMultiTabWin::main);
		programs.put("JSExample", JSExample::main);
		programs.put("StaticWebTable", StaticWebTable::main);
		programs.put("DynamicWebTable", DynamicWebTable::main);

		Map<String, String> results = new LinkedHashMap<>();
		int failed = 0;

		for(Map.Entry<String, Program> program : programs.entrySet()) {
			System.out.println("--- " + program.getKey());
			try {
				program.getValue().run(new String[0]);
				results.put(program.getKey(), "worked");
			} catch (Exception e) {
				failed++;
				e.printStackTrace();
				results.put(program.getKey(), "FAILED");
			}
		}

		System.out.println();
		results.forEach((name, result) -> System.out.printf("%-22s %s%n", name, result));
		System.out.println(programs.size() - failed + " of " + programs.size() + " programs worked");

		if(failed > 0) {
			throw new IllegalStateException(failed + " program(s) failed");
		}

	}

}
