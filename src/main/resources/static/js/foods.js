(() => {
  const filters = document.querySelector('[data-food-filters]');
  if (!filters) return;
  const query = filters.querySelector('[name="q"]');
  const diet = filters.querySelector('[name="diet"]');
  const category = filters.querySelector('[name="category"]');
  const results = document.getElementById(filters.dataset.results);
  const count = document.getElementById('food-count');
  const empty = document.getElementById('food-empty');
  const mode = filters.dataset.mode;
  let timer;

  const el = (tag, className, value) => {
    const node = document.createElement(tag);
    if (className) node.className = className;
    if (value !== undefined) node.textContent = value;
    return node;
  };

  function renderCards(foods) {
    results.replaceChildren();
    for (const food of foods) {
      const card = el('article', 'food-card');
      const image = el('div', 'food-image');
      const url = (food.imageUrl || '').trim();
      if (/^https?:\/\//i.test(url)) {
        const img = el('img'); img.src = url; img.alt = food.name; img.loading = 'lazy';
        img.onerror = () => { img.remove(); image.textContent = '🥗'; };
        image.append(img);
      } else image.textContent = '🥗';
      const body = el('div', 'food-card-body');
      body.append(el('span', 'food-tag', food.dietaryCategory || 'Food'));
      body.append(el('h3', '', food.name));
      body.append(el('small', '', `${food.servingSize || 'Serving'} · ${food.category || 'Other'}`));
      const nutrition = el('div', 'nutrition-line');
      nutrition.append(el('b', '', `${food.calories} kcal`), el('span', '', `${food.protein}g protein`));
      const macros = el('div', 'macro-line');
      macros.append(el('span', '', `${food.carbohydrates}g carbs`), el('span', '', `${food.fat}g fat`));
      body.append(nutrition, macros); card.append(image, body); results.append(card);
    }
  }

  async function update() {
    const params = new URLSearchParams();
    if (query.value.trim()) params.set('q', query.value.trim());
    if (diet.value) params.set('diet', diet.value);
    if (category.value) params.set('category', category.value);
    try {
      const response = await fetch(`/api/foods?${params}`, { headers: { Accept: 'application/json' } });
      if (!response.ok) throw new Error('Could not load foods');
      const foods = await response.json();
      if (mode === 'planner') {
        const picker = document.getElementById('meal-food-picker');
        const selected = picker.value;
        picker.replaceChildren(new Option('Choose a food', ''));
        foods.forEach(food => picker.add(new Option(`${food.name} · ${food.calories} kcal`, food.id)));
        if ([...picker.options].some(option => option.value === selected)) picker.value = selected;
      } else renderCards(foods);
      count.textContent = `${foods.length} ${foods.length === 1 ? 'food' : 'foods'} found`;
      if (empty) empty.hidden = foods.length > 0;
    } catch (error) {
      count.textContent = 'Food results could not be refreshed. Reload the page to retry.';
    }
  }

  filters.addEventListener('input', () => { clearTimeout(timer); timer = setTimeout(update, 180); });
  filters.addEventListener('change', update);
  filters.querySelector('[data-clear-filters]').addEventListener('click', () => {
    query.value = ''; diet.value = ''; category.value = ''; update(); query.focus();
  });
  update();
})();
