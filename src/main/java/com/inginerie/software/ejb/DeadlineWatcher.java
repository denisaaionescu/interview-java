package com.inginerie.software.ejb;

import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.logging.Logger;

/**
 * DeadlineWatcher monitors the final deadline setting and automatically
 * triggers an action when the deadline is reached.
 *
 * This EJB runs on application startup and checks the deadline every 6 hours.
 * Once the deadline has passed, it calls the appropriate function in ApplicationBean.
 */
@Singleton
@Startup
public class DeadlineWatcher {
    private static final Logger LOG = Logger.getLogger(DeadlineWatcher.class.getName());

    @Inject
    private SettingBean settingBean;

    @Inject
    private ApplicationBean applicationBean;

    private boolean deadlineTriggered = false;

    /**
     * Scheduled method that runs every 24 hours (daily at midnight) to check if the final deadline has been reached.
     * Uses a persistent flag to ensure the deadline action is only triggered once.
     */
    @Schedule(hour = "0", minute = "0", second = "0", persistent = false)
    public void checkFinalDeadline() {
        LOG.info("Checking final deadline...");

        // If the deadline was already triggered, skip checking
        if (deadlineTriggered) {
            LOG.info("Final deadline action was already triggered. Skipping.");
            return;
        }

        try {
            Date deadline = settingBean.getFinalDeadlineSetting();
            Date now = new Date();

            LOG.info("Current time: " + now + ", Final deadline: " + deadline);

            if (now.after(deadline)) {
                LOG.info("Final deadline has been reached! Triggering action...");
                onFinalDeadlineReached();
                deadlineTriggered = true;
            } else {
                LOG.info("Final deadline has not been reached yet.");
            }
        } catch (Exception e) {
            LOG.severe("Error checking final deadline: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Called when the final deadline is reached.
     * This method will call the appropriate function in ApplicationBean.
     */
    private void onFinalDeadlineReached() {
        LOG.info("Executing final deadline action...");
        try {
            applicationBean.handleFinalDeadlineReached();
            LOG.info("Final deadline action completed successfully.");
        } catch (Exception e) {
            LOG.severe("Error executing final deadline action: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Resets the deadline trigger flag. This should be called when the deadline is updated
     * to allow the watcher to trigger again for the new deadline.
     */
    public void resetDeadlineTrigger() {
        LOG.info("Resetting deadline trigger flag.");
        deadlineTriggered = false;
    }
}
