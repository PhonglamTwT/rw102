const ACCOUNT_API_URL = "http://localhost:8080/api/v1/accounts";
const DEPARTMENT_API_URL = "http://localhost:8080/api/v1/departments";
const POSITION_API_URL = "http://localhost:8080/api/v1/positions";

var idUpdate = -1; // id cần update
var departmentList = [];
var positionList = [];

loadDepartmentOptions();
loadPositionOptions();
loadTable();

function loadDepartmentOptions() {
  var $el = $("#inputDepartmentId");
  if (!$el.length || !$el.is("select")) return;

  $.ajax({
    type: "GET",
    url: DEPARTMENT_API_URL,
    dataType: "JSON",
    success: function (response) {
      departmentList = response || [];
      $el.empty().append('<option value="">-- Chọn Department --</option>');
      for (var i = 0; i < departmentList.length; i++) {
        $el.append(
          `<option value="${departmentList[i].id}">${departmentList[i].name}</option>`,
        );
      }
    },
  });
}

function loadPositionOptions() {
  var $el = $("#inputPositionId");
  if (!$el.length || !$el.is("select")) return;

  $.ajax({
    type: "GET",
    url: POSITION_API_URL,
    dataType: "JSON",
    success: function (response) {
      positionList = response || [];
      $el.empty().append('<option value="">-- Chọn Position --</option>');
      for (var i = 0; i < positionList.length; i++) {
        $el.append(
          `<option value="${positionList[i].id}">${positionList[i].name}</option>`,
        );
      }
    },
  });
}

// hiển thị danh sách account
function loadTable() {
  var keyword = ($("#inputSearch").val() || "").trim().toLowerCase();

  $.ajax({
    type: "GET",
    url: ACCOUNT_API_URL,
    dataType: "JSON",
    success: function (response) {
      var filteredAccounts = response || [];

      if (keyword !== "") {
        filteredAccounts = filteredAccounts.filter(function (item) {
          var username = (item.username || "").toLowerCase();
          var email = (item.email || "").toLowerCase();
          var fullName = (item.fullName || "").toLowerCase();
          var deptName = (item.departmentName || "").toLowerCase();
          var posName = (item.positionName || "").toLowerCase();
          return (
            username.indexOf(keyword) !== -1 ||
            email.indexOf(keyword) !== -1 ||
            fullName.indexOf(keyword) !== -1 ||
            deptName.indexOf(keyword) !== -1 ||
            posName.indexOf(keyword) !== -1
          );
        });
      }

      $(".account-table-body").empty(); // xóa hết nội dung trong tbody

      if (filteredAccounts.length === 0) {
        $(".account-table-body").append(
          '<tr><td colspan="7" class="text-center">No account found!</td></tr>',
        );
        return;
      }

      for (var i = 0; i < filteredAccounts.length; i++) {
        var acc = filteredAccounts[i];
        $(".account-table-body").append(`<tr>
                    <td>${acc.id}</td>
                    <td>${acc.username}</td>
                    <td>${acc.email}</td>
                    <td>${acc.fullName}</td>
                    <td>${acc.departmentName != null ? acc.departmentName : "-"}</td>
                    <td>${acc.positionName != null ? acc.positionName : "-"}</td>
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

// search khi nhấn Enter
$("#inputSearch").on("keypress", function (e) {
  if (e.which === 13) {
    e.preventDefault();
    loadTable();
  }
});

function deleteAccount(id) {
  var confirm = window.confirm("Bạn có chắc chắn muốn xóa account này không?");
  if (confirm) {
    $.ajax({
      type: "DELETE",
      url: ACCOUNT_API_URL + "/" + id,
      success: function () {
        loadTable();
        alert("Delete successfully!");
      },
    });
  }
}

function create() {
  var v_username = $("#inputUsername").val().trim();
  var v_email = $("#inputEmail").val().trim();
  var v_fullName = $("#inputFullName").val().trim();
  var v_departmentId = $("#inputDepartmentId").val();
  var v_positionId = $("#inputPositionId").val();

  var newAccount = {
    username: v_username,
    email: v_email,
    fullName: v_fullName,
    departmentId: v_departmentId ? Number(v_departmentId) : null,
    positionId: v_positionId ? Number(v_positionId) : null,
  };

  $.ajax({
    type: "POST",
    url: ACCOUNT_API_URL,
    data: JSON.stringify(newAccount),
    contentType: "application/json",
    success: function () {
      resetModal();
      $("#modal-id").modal("hide");
      loadTable();
      alert("Create account successfully!");
    },
    error: function (xhr) {
      alert("Create failed: " + (xhr.responseText || xhr.status));
    },
  });
}

function editAccount(id) {
  idUpdate = id;
  $.ajax({
    type: "GET",
    url: ACCOUNT_API_URL + "/" + id,
    dataType: "JSON",
    success: function (response) {
      if (!response) {
        alert("Account not found!");
        $("#modal-id").modal("hide");
        return;
      }

      $("#inputUsername").val(response.username);
      $("#inputEmail").val(response.email);
      $("#inputFullName").val(response.fullName);

      // AccountDTO trả về departmentName & positionName -> dò ngược sang id để chọn option
      var matchedDept = departmentList.find(function (d) {
        return d.name === response.departmentName;
      });
      $("#inputDepartmentId").val(matchedDept ? matchedDept.id : "");

      var matchedPos = positionList.find(function (p) {
        return String(p.name) === String(response.positionName);
      });
      $("#inputPositionId").val(matchedPos ? matchedPos.id : "");
    },
    error: function () {
      alert("Account not found!");
      $("#modal-id").modal("hide");
      loadTable();
    },
  });
}

function update() {
  var v_username = $("#inputUsername").val().trim();
  var v_email = $("#inputEmail").val().trim();
  var v_fullName = $("#inputFullName").val().trim();
  var v_departmentId = $("#inputDepartmentId").val();
  var v_positionId = $("#inputPositionId").val();

  var updateAccount = {
    username: v_username,
    email: v_email,
    fullName: v_fullName,
    departmentId: v_departmentId ? Number(v_departmentId) : null,
    positionId: v_positionId ? Number(v_positionId) : null,
  };

  $.ajax({
    type: "PUT",
    url: ACCOUNT_API_URL + "/" + idUpdate,
    data: JSON.stringify(updateAccount),
    contentType: "application/json",
    success: function () {
      resetModal();
      $("#modal-id").modal("hide");
      alert("Update account successfully!");
      loadTable();
    },
    error: function (xhr) {
      alert("Update failed: " + (xhr.responseText || xhr.status));
    },
  });
}

function resetModal() {
  $("#inputUsername").val("");
  $("#inputEmail").val("");
  $("#inputFullName").val("");
  $("#inputDepartmentId").val("");
  $("#inputPositionId").val("");
  idUpdate = -1;
}

$("#modal-id").on("hidden.bs.modal", function () {
  resetModal();
});

$("#modal-id").on("show.bs.modal", function () {
  $(".modal-title").empty();
  $(".modal-title").append(
    idUpdate === -1 ? "Create account" : "Update account",
  );
});

function save() {
  if (idUpdate === -1) {
    create();
  } else {
    update();
  }
}
