package crm.preset.lifecycle;

import crm.preset.db.account.AccountRepository;
import crm.preset.registry.PresetRegistry;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Set;

public class PresetTestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        PresetRegistry registry = (PresetRegistry) result.getTestContext().getAttribute("presetRegistry");

        if (registry == null) {
            throw new IllegalStateException("registry не может быть null");
        }

        Set<Long> before = registry.getAllPresetIds();

        result.setAttribute("presetsBefore", before);

    }

    @Override
    public void onTestFailure(ITestResult result) {

        PresetRegistry registry = (PresetRegistry) result.getTestContext().getAttribute("presetRegistry");

        if (registry == null) {
            throw new IllegalStateException("registry не может быть null");
        }

        AccountRepository accountRepository = (AccountRepository) result.getTestContext().getAttribute("accountRepository");

        if (accountRepository == null) {
            throw new IllegalStateException("accountRepository не может быть null");
        }

        Set<Long> before = (Set<Long>) result.getAttribute("presetsBefore");

        if (before == null) {
            before = Set.of();
        }

        Set<Long> now = registry.getAllPresetIds();

        for (Long id : now) {
            if (!before.contains(id)) {
                try {
                    accountRepository.cleanup(id);
                    System.out.println("Успешно удалены аккаунты: id=" + id);

                } catch (Exception e) {
                    System.err.println("Ошибка при удалении preset id=" + id + ": " + e.getMessage());
                } finally {
                    registry.remove(id);
                }
            }
        }

    }

}