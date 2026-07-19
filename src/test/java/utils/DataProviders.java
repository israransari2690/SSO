package utils;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "loginTestData")
    public Object[][] getLoginTestData() {
        String filePath = "src/test/java/testData/login_test_data.xlsx";
        return ExcelUtil.getData(filePath, "Sheet1");
    }


    @DataProvider(name = "forgotPasswordData")
    public Object[][] getForgotPasswordData() {
        return new Object[][]{
                {"israr.ansari@gmail.com", "OTP Verification"},
                {"ISRar.ANSARI@GMAIL.COM", "OTP Verification"},
                {"israr+test@gmail.com", "OTP Verification"},
                {"  israr.ansari@gmail.com  ", "OTP Verification"},
                {"israr.gmail.com", "OTP Verification"},
                {"israr@", "OTP Verification"},
                {"@gmail.com", "OTP Verification"},
                {" ", "Error"},
                {"","The Email field is required."},
                {"' OR 1=1 --", "OTP Verification"},
                {"<script>alert(1)</script>", "OTP Verification"},
                {"random12345@gmail.com", "OTP Verification"}
        };
    }

    @DataProvider(name = "branchData")
    public Object[][] getBranchData() {
        String filePath = "src/test/java/testData/Branch_data.xlsx";
        return ExcelUtil.getData(filePath, "Sheet1");
    }

    @DataProvider(name = "validBranchSearchData")
    public Object[][] getValidBranchSearchData() {
        return new Object[][]{
                {"Branch A", "Branch A"},
                {"branch a", "Branch A"},
                {"BRANCH A", "Branch A"},
        };
    }

    @DataProvider(name = "invalidBranchSearchData")
    public Object[][] getInvalidBranchSearchData() {
        return new Object[][]{
                {"XYZ123Invalid", "No records found"},
                {"  ", "Showing"},
                {"'OR '1'='1", "No records found"},
        };
    }

    @DataProvider(name = "validDepartmentData")
    public Object[][] getValidDepartmentData() {
        return new Object[][]{
                {"My Department","My Description"},
                {"a", "a"},
                {"Verify Long characters......", "My Description"},
                {"<script>alert(1)</script>","<script>alert(1)</script>"},
                {"'OR '1'='1","'OR '1'='1"},
                {"@#$%^&*","!@#%^^^^"}
        };
    }

    @DataProvider(name = "inValidDepartmentData")
    public Object[][] getDepartmentData() {
        return new Object[][]{
                {"","My Description"},
                {"", ""},
                {"", "My Description"}
        };
    }
    @DataProvider(name = "validTeamData")
    public Object[][] validTeamData() {
        return new Object[][] {
                {"John", "Doe", "john.doe1@test.com", "9876543210", "johndoe1", "Pass@123","Pass@123"},
                {"Jane", "Smith", "jane.smith1@test.com", "9123456780", "janesmith1", "Pass@123","Pass@123"}
        };
    }
}
