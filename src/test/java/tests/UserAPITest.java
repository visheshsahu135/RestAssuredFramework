package tests;

import base.BaseTest;
import io.restassured.response.Response;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import services.UserService;

public class UserAPITest extends BaseTest {

    @Test
    public void testGetUser() {
        Response res = UserService.getUserById(2);
        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertNotNull(res.jsonPath().getString("data.first_name"));
    }

    @Test
    public void testCreateUser() {
        User user = new User();
        user.setName("Jane Doe");
        user.setJob("Engineer");

        Response res = UserService.createUser(user);
        Assert.assertEquals(res.getStatusCode(), 201);
        Assert.assertEquals(res.jsonPath().getString("name"), "Jane Doe");
        Assert.assertEquals(res.jsonPath().getString("job"), "Engineer");
    }

    @Test
    public void testGetUsersList() {
        Response res = UserService.getUsersList();
        Assert.assertEquals(res.getStatusCode(), 200);
        Assert.assertTrue(res.jsonPath().getList("data").size() > 0);
    }
}