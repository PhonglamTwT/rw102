const ACCOUNT_API_URL = "http://localhost:8080/api/v1/accounts";
var idUpdate = -1; // id cần update

// hiển thị danh sách account
loadTable();

// hiển thị danh sách account
function loadTable() {
  // lấy giá trị ô search
  var keyword = $("#inputSearch").val().trim().toLowerCase();

  // call API để lấy danh sách account
  $.ajax({
    type: "GET",
    url: ACCOUNT_API_URL,
    dataType: "JSON",
    success: function (response) {
      var filteredAccounts = response;

      // lọc theo keyword (username, email hoặc fullName chứa keyword)
      if (keyword !== "") {
        filteredAccounts = response.filter(function (item) {
          var username = (item.username || "").toLowerCase();
          var email = (item.email || "").toLowerCase();
          var fullName = (item.fullName || "").toLowerCase();
          return (
            username.indexOf(keyword) !== -1 ||
            email.indexOf(keyword) !== -1 ||
            fullName.indexOf(keyword) !== -1
          );
        });
      }

      $(".account-table-body").empty(); // xóa hết nội dung trong tbody

      if (filteredAccounts.length === 0) {
        $(".account-table-body").append(
          '<tr><td colspan="6" class="text-center">No account found!</td></tr>',
        );
        return;
      }

      for (var i = 0; i < filteredAccounts.length; i++) {
        var acc = filteredAccounts[i];
        var deptName = acc.department ? acc.department.name : "";

        $(".account-table-body").append(`<tr>
                            <td>${acc.id}</td>
                            <td>${acc.username}</td>
                            <td>${acc.email}</td>
                            <td>${acc.fullName}</td>
                            <td>${deptName}</td>
                            <td>
                                <a class="btn btn-warning" data-toggle="modal" href="#modal-id" onclick="editAccount(${acc.id})">
                                    <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>
                                </a>
                                <button type="button" class="btn btn-danger" onclick="deleteAccount(${acc.id})">
                                    <span class="glyphicon glyphicon-trash" aria-hidden="true"></span>
                                </button>
                            </td>
                        </tr>`);
      }
    },
  });
}

// nhấn Enter trong ô search cũng gọi tìm kiếm
$("#inputSearch").on("keypress", function (e) {
  if (e.which === 13) {
    e.preventDefault();
    loadTable();
  }
});

function deleteAccount(id) {
  var confirm = window.confirm("Bạn có chắc chắn muốn xóa account này không?");
  if (confirm) {
    // call API để xóa dữ liệu
    $.ajax({
      type: "DELETE",
      url: ACCOUNT_API_URL + "/" + id,
      success: function () {
        loadTable(); // load lại danh sách account
        alert("Delete successfully!");
      },
    });
  }
}

function create() {
  // - lấy dữ liệu từ các ô input
  var v_username = $("#inputUsername").val().trim();
  var v_email = $("#inputEmail").val().trim();
  var v_fullName = $("#inputFullName").val().trim();
  var v_departmentId = $("#inputDepartmentId").val();

  // - tạo ra 1 object JS khớp với Account entity ở backend
  var newAccount = {
    username: v_username,
    email: v_email,
    fullName: v_fullName,
    department: v_departmentId ? { id: Number(v_departmentId) } : null,
  };

  // - call api tạo account JSON
  $.ajax({
    type: "POST",
    url: ACCOUNT_API_URL,
    data: JSON.stringify(newAccount),
    contentType: "application/json",
    success: function () {
      // - reset lại các ô input
      resetModal();

      // - đóng modal đi
      $("#modal-id").modal("hide");

      // - gọi đến function loadTable để hiển thị lại ds
      loadTable();

      // thông báo tạo thành công
      alert("Create account successfully!");
    },
  });
}

function editAccount(id) {
  idUpdate = id; // lưu lại id cần update
  // call api để tìm ra account tương ứng
  $.ajax({
    type: "GET",
    url: ACCOUNT_API_URL + "/" + id,
    dataType: "JSON",
    success: function (response) {
      // tồn tại
      $("#inputUsername").val(response.username);
      $("#inputEmail").val(response.email);
      $("#inputFullName").val(response.fullName);
      $("#inputDepartmentId").val(
        response.department ? response.department.id : "",
      );
    },
    error: function () {
      // ko tồn tại
      alert("Account not found!");
      $("#modal-id").modal("hide");
      loadTable();
    },
  });
}

function update() {
  // - lấy dữ liệu từ các ô input
  var v_username = $("#inputUsername").val().trim();
  var v_email = $("#inputEmail").val().trim();
  var v_fullName = $("#inputFullName").val().trim();
  var v_departmentId = $("#inputDepartmentId").val();

  var updateAccount = {
    username: v_username,
    email: v_email,
    fullName: v_fullName,
    department: v_departmentId ? { id: Number(v_departmentId) } : null,
  };

  // call API update account
  $.ajax({
    type: "PUT",
    url: ACCOUNT_API_URL + "/" + idUpdate,
    data: JSON.stringify(updateAccount),
    contentType: "application/json",
    success: function () {
      // - reset lại các ô input
      resetModal();

      // - đóng modal đi
      $("#modal-id").modal("hide");

      // thông báo update thành công
      alert("Update account successfully!");

      // - gọi đến function loadTable để hiển thị lại ds
      loadTable();
    },
  });
}

function resetModal() {
  $("#inputUsername").val("");
  $("#inputEmail").val("");
  $("#inputFullName").val("");
  $("#inputDepartmentId").val("");
  idUpdate = -1; // reset lại idUpdate
}

// khi đóng modal thì reset lại các ô input
$("#modal-id").on("hidden.bs.modal", function () {
  resetModal();
});

// khi mở modal thì hiển thị title tương ứng Create/Update account
$("#modal-id").on("show.bs.modal", function () {
  $(".modal-title").empty(); // xóa hết nội dung trong modal-title
  $(".modal-title").append(
    idUpdate === -1 ? "Create account" : "Update account",
  );
});

// create + update
function save() {
  if (idUpdate === -1) {
    create();
  } else {
    update();
  }
}
