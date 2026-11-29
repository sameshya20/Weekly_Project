(() => {
  const filter = document.getElementById('analytics-filter');
  if (!filter || typeof Chart === 'undefined') return;
  const status = document.getElementById('analytics-status');
  const chartInstances = {};
  const colors = ['#48775e', '#d79a70', '#8999bf', '#79aeb2', '#b2c78e'];

  function paint(id, type, points, label, color, emptyMessage, opts = {}) {
    const canvas = document.getElementById(id);
    const empty = canvas?.parentElement.querySelector('.chart-empty');
    if (!canvas || !empty) return;
    const values = points.map(point => Number(point.value));
    const hasValues = opts.allowZero ? values.length > 0 : values.some(value => value > 0);
    canvas.hidden = !hasValues;
    empty.hidden = hasValues;
    if (!hasValues) { empty.textContent = emptyMessage; chartInstances[id]?.destroy(); return; }
    empty.hidden = true;
    chartInstances[id]?.destroy();
    chartInstances[id] = new Chart(canvas, {
      type,
      data: {
        labels: points.map(point => point.label),
        datasets: [{
          label, data: values, borderColor: color,
          backgroundColor: type === 'doughnut' ? colors : `${color}35`,
          borderWidth: type === 'line' ? 2.5 : 1,
          borderRadius: type === 'bar' ? 7 : 0,
          fill: type === 'line', tension: 0.35, pointRadius: type === 'line' ? 3 : 0
        }]
      },
      options: {
        responsive: true, maintainAspectRatio: false,
        plugins: { legend: { display: type === 'doughnut', position: 'bottom', labels: { usePointStyle: true, boxWidth: 8 } } },
        scales: type === 'doughnut' ? {} : { y: { beginAtZero: true, grid: { color: '#edf1ed' } }, x: { grid: { display: false } } }
      }
    });
  }

  async function load() {
    const from = filter.elements.from.value;
    const to = filter.elements.to.value;
    if (!from || !to || from > to) { status.textContent = 'Choose a valid date range.'; return; }
    status.textContent = 'Updating charts…';
    try {
      const response = await fetch(`/api/analytics?from=${encodeURIComponent(from)}&to=${encodeURIComponent(to)}`, { headers: { Accept: 'application/json' } });
      if (!response.ok) throw new Error('Analytics could not be loaded. Choose a range up to one year.');
      const data = await response.json();
      paint('dailyCaloriesChart', 'bar', data.dailyCalories, 'kcal', colors[0], 'No meals logged for this date.');
      paint('weeklyCaloriesChart', 'bar', data.weeklyCalories, 'kcal', colors[0], 'No meals in this date range.');
      paint('macroChart', 'doughnut', [{label:'Protein',value:data.protein},{label:'Carbohydrates',value:data.carbohydrates},{label:'Fat',value:data.fat}], 'grams', colors[2], 'No nutrition data in this date range.');
      paint('weightChart', 'line', data.weight, 'kg', colors[3], 'No weight entries in this date range.');
      paint('waterChart', 'bar', data.water, 'ml', colors[4], 'No water logged in this date range.');
      status.textContent = `${from} to ${to}`;
    } catch (error) { status.textContent = error.message || 'Could not update charts.'; }
  }
  filter.addEventListener('submit', event => { event.preventDefault(); load(); });
  load();
})();
