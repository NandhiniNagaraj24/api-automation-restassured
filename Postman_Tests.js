// Verify Status Code
pm.test("Status code is 201", function () {
    pm.response.to.have.status(201);
});

// Verify Title
pm.test("Verify Title", function () {
    let response = pm.response.json();
    pm.expect(response.title).to.eql("Automation Testing");
});

// Verify Body
pm.test("Verify Body", function () {
    let response = pm.response.json();
    pm.expect(response.body).to.eql("Learning REST Assured with Java");
});

// Verify User ID
pm.test("Verify User ID", function () {
    let response = pm.response.json();
    pm.expect(response.userId).to.eql(1);
});

// Verify ID
pm.test("Verify ID", function () {
    let response = pm.response.json();
    pm.expect(response.id).to.eql(101);
});
