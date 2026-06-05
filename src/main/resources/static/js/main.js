document.addEventListener('DOMContentLoaded', function () {
  var deleteForms = document.querySelectorAll('form[action*="delete"]')
  deleteForms.forEach(function (form) {
    form.addEventListener('submit', function (e) {
      if (!confirm('确认删除? 此操作不可撤销。')) {
        e.preventDefault()
      }
    })
  })

  var alerts = document.querySelectorAll('.alert')
  alerts.forEach(function (alert) {
    setTimeout(function () {
      alert.style.transition = 'opacity 0.5s'
      alert.style.opacity = '0'
      setTimeout(function () {
        alert.remove()
      }, 500)
    }, 5000)
  })

  var tables = document.querySelectorAll('.table')
  tables.forEach(function (table) {
    var rows = table.querySelectorAll('tbody tr')
    rows.forEach(function (row) {
      row.addEventListener('mouseenter', function () {
        this.style.transition = 'background 0.15s'
      })
    })
  })
})
