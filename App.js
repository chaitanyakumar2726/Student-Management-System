function confirmDelete(id) {
  if (confirm("Delete student with ID " + id + " ?")) {
    // create form and submit POST to delete-student
    var form = document.createElement('form');
    form.method = 'post';
    form.action = 'delete-student';

    var input = document.createElement('input');
    input.type = 'hidden';
    input.name = 'id';
    input.value = id;
    form.appendChild(input);

    document.body.appendChild(form);
    form.submit();
  }
}
