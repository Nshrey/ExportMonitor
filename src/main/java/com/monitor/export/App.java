package com.monitor.export;

import com.monitor.export.model.JobHistory;
import com.monitor.export.config.ConfigLoader;
import com.monitor.export.rest.RestClient;
import com.monitor.export.rest.RestUrlBuilder;
import com.monitor.export.service.EmailService;
import com.monitor.export.service.JobHistoryEvaluator;
import com.monitor.export.util.JsonParserUtil;
import com.monitor.export.util.MonitorLogger;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.ArrayList;

public class App {

    private static String buildHtmlTable(List<JobHistory> jobs) {

        String env = ConfigLoader.get("environment");

        StringBuilder sb = new StringBuilder();

        sb.append("<html><body>");
        sb.append("<h3>Overdue Scheduled Export Jobs</h3>");

        sb.append("<p><b>Environment:</b> ")
          .append(env)
          .append("</p>");

        sb.append("<p><b>Total jobs:</b> ")
          .append(jobs.size())
          .append("</p>");

        sb.append("<table border='1' cellpadding='5' cellspacing='0'>");
        sb.append("<tr>")
          .append("<th>GroupKey</th>")
          .append("<th>State</th>")
          .append("<th>Progress</th>")
          .append("<th>Scheduled At</th>")
          .append("</tr>");

        for (JobHistory job : jobs) {
            sb.append("<tr>")
              .append("<td>").append(job.getGroupKey1()).append("</td>")
              .append("<td>").append(job.getCurrentState()).append("</td>")
              .append("<td>").append(job.getProgress()).append("</td>")
              .append("<td>").append(job.getScheduledAt()).append("</td>")
              .append("</tr>");
        }

        sb.append("</table>");
        sb.append("</body></html>");

        return sb.toString();
    }

    public static void main(String[] args) {

        String env = ConfigLoader.get("environment");
        ZonedDateTime runTime = ZonedDateTime.now();

        try {
            // 1️⃣ Build URL and call API
            String url = RestUrlBuilder.buildJobHistoryUrl();
            String jsonResponse = RestClient.executeGet(url);

            // 2️⃣ Parse JSON
            List<JobHistory> jobs =
                    JsonParserUtil.parseJobHistory(jsonResponse);

            // 3️⃣ Collect overdue jobs
            List<JobHistory> overdueScheduledJobs = new ArrayList<>();

            for (JobHistory job : jobs) {
                if (JobHistoryEvaluator.shouldSendAlert(job)) {
                    overdueScheduledJobs.add(job);
                }
            }

            // 4️⃣ Act based on result
            if (!overdueScheduledJobs.isEmpty()) {

                String subject =
                        "[" + env + "] ExportMonitor Alert – Overdue Scheduled Exports";

                String body = buildHtmlTable(overdueScheduledJobs);

                EmailService.sendAlert(subject, body);

                MonitorLogger.info(
                        "[" + env + "] Alert sent. Overdue jobs: "
                        + overdueScheduledJobs.size()
                        + " | Run time: " + runTime
                );

            } else {

                MonitorLogger.info(
                        "[" + env + "] Job ran successfully. "
                        + "No jobs past scheduled time. "
                        + "Run time: " + runTime
                );
            }

        } catch (Exception e) {
            MonitorLogger.error(
                    "[" + env + "] Job execution failed at " + runTime, e
            );
        }
    }
}
