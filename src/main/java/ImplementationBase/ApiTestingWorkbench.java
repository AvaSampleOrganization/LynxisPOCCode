
package ImplementationBase;

import org.testng.Assert;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.json.JSONObject;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.Properties;
import java.util.function.Supplier;
import org.apache.poi.sl.draw.geom.Path;
import org.testng.AssertJUnit;
import org.testng.Assert;
import io.restassured.RestAssured;

public class ApiTestingWorkbench {

    protected static ExtentReports extent;
    protected static ExtentTest test;
    protected static ExtentTest node;
    protected static String folderName;
	public RemoteWebDriver driver;
    
    public ApiTestingWorkbench(RemoteWebDriver driver, ExtentTest node) { 
		this.driver = driver;
		ApiTestingWorkbench.node = node;
	}
    
    static {
        initializeReport();
    }

    private static void initializeReport() {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        folderName = "api_reports/" + timeStamp;

        File folder = new File("./" + folderName);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        extent = new ExtentReports();
        ExtentSparkReporter reporter = new ExtentSparkReporter("./" + folderName + "/api_test_result.html");
        extent.attachReporter(reporter);
    }

    public void setupTest(String testName, String testDescription, String category, String author) {
        test = extent.createTest(testName, testDescription);
        test.assignCategory(category);
        test.assignAuthor(author);
        node = test.createNode(testName);
    }

    public void reportStep(String msg, String status) {
        switch (status.toLowerCase()) {
            case "pass":
                node.pass(msg);
                break;
            case "fail":
                Assert.fail(msg);
                break;
            case "info":
                node.info(msg);
                break;
            default:
                node.info(msg);
        }
    }

    public void reportApiRequest(String endpoint, String method, String requestBody) {
        node.info("API Request: " + method + " " + endpoint);
        if (requestBody != null && !requestBody.isEmpty()) {
            node.info("Request Body: " + requestBody);
        }
    }

    public void reportApiResponse(Response response) {
        node.info("Response Status Code: " + response.getStatusCode());
        node.info("Response Body: " + response.getBody().asString());
    }

    public String getURL(String module, String url) {
        String value = null;
        try {
            FileInputStream file = new FileInputStream("./src/main/resources/locators repositories/" + module + ".properties");
            Properties properties = new Properties();
            properties.load(file);
            value = properties.getProperty(url);
        } catch (Exception e) {
            reportStep("Error accessing properties file: " + e.getMessage(), "fail");
        }
        return value;
    }

    public String getSecKey(String module, String SecKey) {
        String value = null;
        try {
            FileInputStream file = new FileInputStream("./src/main/resources/locators repositories/" + module + ".properties");
            Properties properties = new Properties();
            properties.load(file);
            value = properties.getProperty(SecKey);
        } catch (Exception e) {
            reportStep("Error accessing properties file: " + e.getMessage(), "fail");
        }
        return value;
    }

    public void setupBaseURI(String module, String urlKey) {
        String apiUrl = getURL(module, urlKey);
        RestAssured.baseURI = apiUrl;
        reportStep("Base URI set to: " + apiUrl, "info");
    }

    public String readJsonFile(String filePath) throws Exception {
    	//String[] additionalPaths = {"subdirA", "subdirB", "file.json"};
        String content = new String(Files.readAllBytes(Paths.get(filePath)));
        reportStep("JSON file readed successfully: " + filePath, "info");
        System.out.println("JSON file readed successfully: " + filePath);
        return content;
    }

    public Response sendGetRequest(String endpoint, Map<String, String> params, Map<String, String> headers) throws Exception {
        reportApiRequest(endpoint, "GET", null);
        RequestSpecification request = RestAssured.given();
        if (params != null) {
            request.queryParams(params);
        }
        if (headers != null) {
            request.headers(headers);
        }
        Response response = request.get(endpoint);
        reportApiResponse(response);
        return response;
    }

    public Response sendPostRequest(String endpoint, String requestBody, Map<String, String> headers) throws Exception {
        reportApiRequest(endpoint, "POST", requestBody);
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody);
        if (headers != null) {
            request.headers(headers);
        }
        Response response = request.post(endpoint);
        reportApiResponse(response);
        return response;
    }

    public Response sendPutRequest(String endpoint, String requestBody, Map<String, String> headers) throws Exception {
        reportApiRequest(endpoint, "PUT", requestBody);
        RequestSpecification request = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody);
        if (headers != null) {
            request.headers(headers);
        }
        Response response = request.put(endpoint);
        reportApiResponse(response);
        return response;
    }

    public Response sendDeleteRequest(String endpoint, Map<String, String> headers) throws Exception {
        reportApiRequest(endpoint, "DELETE", null);
        RequestSpecification request = RestAssured.given();
        if (headers != null) {
            request.headers(headers);
        }
        Response response = request.delete(endpoint);
        reportApiResponse(response);
        return response;
    }

    public String extractValueFromResponse(Response response, String key) throws Exception {
        JSONObject jsonResponse = new JSONObject(response.asString());
        if (jsonResponse.has(key)) {
            String value = jsonResponse.getString(key);
            reportStep("Extracted value for key '" + key + "': " + value, "info");
            return value;
        } else {
            reportStep("Key '" + key + "' not found in response", "fail");
            return null;
        }
    }

    public boolean verifyStatusCode(Response response, int expectedStatusCode) throws Exception {
        int actualStatusCode = response.getStatusCode();
        if (actualStatusCode == expectedStatusCode) {
            reportStep("Status code verification passed. Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode, "pass");
            return true;
        } else {
            reportStep("Status code verification failed. Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode, "fail");
            return false;
        }
    }

    public boolean isKeyPresentInResponse(Response response, String key) throws Exception {
        JSONObject jsonResponse = new JSONObject(response.asString());
        boolean isPresent = jsonResponse.has(key);
        if (isPresent) {
            reportStep("Key '" + key + "' is present in the response", "pass");
        } else {
            reportStep("Key '" + key + "' is not present in the response", "fail");
        }
        return isPresent;
    }

    public void waitForCondition(Supplier<Boolean> condition, int timeoutInSeconds) throws Exception {
        int waited = 0;
        while (!condition.get() && waited < timeoutInSeconds) {
            Thread.sleep(1000);
            waited++;
        }
        if (waited >= timeoutInSeconds) {
            reportStep("Condition not met within " + timeoutInSeconds + " seconds", "fail");
            throw new RuntimeException("Condition not met within " + timeoutInSeconds + " seconds");
        } else {
            reportStep("Condition met within " + waited + " seconds", "pass");
        }
    }

    public void validateResponseTime(Response response, long maxTime) throws Exception {
        long responseTime = response.getTime();
        if (responseTime <= maxTime) {
            reportStep("Response time is within acceptable limit. Actual: " + responseTime + "ms, Max: " + maxTime + "ms", "pass");
        } else {
            reportStep("Response time exceeded limit. Actual: " + responseTime + "ms, Max: " + maxTime + "ms", "fail");
        }
    }

    public void finishReport() {
        extent.flush();
    }
}