// Домашнє завдання: цикли for, while, do while

const choice = Number(prompt(
  "Оберіть тип циклу:\n1 - for\n2 - while\n3 - do while\n4 - Додаткове завдання"
));

if (choice === 1) {
  const task = Number(prompt("Оберіть завдання (1-5):\n1 - числа від 1 до 100\n2 - сума від 1 до N\n3 - таблиця множення\n4 - парні числа від A до B\n5 - факторіал"));

  switch (task) {
    case 1:
      for (let i = 1; i <= 100; i++) console.log(i);
      break;
    case 2: {
      const n = Number(prompt("Введіть N:"));
      let sum = 0;
      for (let i = 1; i <= n; i++) sum += i;
      console.log("Сума:", sum);
      break;
    }
    case 3: {
      const number = Number(prompt("Введіть число:"));
      for (let i = 1; i <= 10; i++) console.log(number + " * " + i + " = " + number * i);
      break;
    }
    case 4: {
      const a = Number(prompt("Введіть A:"));
      const b = Number(prompt("Введіть B:"));
      for (let i = a; i <= b; i++) if (i % 2 === 0) console.log(i);
      break;
    }
    case 5: {
      const n = Number(prompt("Введіть натуральне N (до 20):"));
      let factorial = 1;
      for (let i = 1; i <= n; i++) factorial *= i;
      console.log("Факторіал:", factorial);
      break;
    }
    default:
      console.log("Невірний номер завдання.");
  }

} else if (choice === 2) {
  const task = Number(prompt("Оберіть завдання (1-5):\n1 - числа від N до 1\n2 - сума цифр числа\n3 - кількість цифр\n4 - степені двійки до N\n5 - вгадай число"));

  switch (task) {
    case 1: {
      let n = Number(prompt("Введіть N:"));
      while (n >= 1) {
        console.log(n);
        n--;
      }
      break;
    }
    case 2: {
      let value = Number(prompt("Введіть додатне число:"));
      let digitSum = 0;
      while (value > 0) {
        digitSum += value % 10;
        value = Math.floor(value / 10);
      }
      console.log("Сума цифр:", digitSum);
      break;
    }
    case 3: {
      let number = Math.abs(Number(prompt("Введіть натуральне число:")));
      let count = 0;
      while (number > 0) {
        count++;
        number = Math.floor(number / 10);
      }
      console.log("Кількість цифр:", count);
      break;
    }
    case 4: {
      const limit = Number(prompt("Введіть N:"));
      let x = 1;
      while (x <= limit) {
        console.log(x);
        x *= 2;
      }
      break;
    }
    case 5: {
      const secret = 25;
      let guess = 0;
      while (guess !== secret) {
        guess = Number(prompt("Вгадайте число:"));
        if (guess < secret) console.log("Загадане число більше.");
        else if (guess > secret) console.log("Загадане число менше.");
      }
      console.log("Ви вгадали!");
      break;
    }
    default:
      console.log("Невірний номер завдання.");
  }

} else if (choice === 3) {
  const task = Number(prompt("Оберіть завдання (1-5):\n1 - введення додатного числа\n2 - калькулятор\n3 - меню\n4 - перевірка пароля\n5 - вгадай число"));

  switch (task) {
    case 1: {
      let n;
      do {
        n = Number(prompt("Введіть додатне число:"));
      } while (n <= 0);
      console.log("Число:", n);
      break;
    }
    case 2: {
      let again;
      do {
        const a = Number(prompt("Введіть перше число:"));
        const b = Number(prompt("Введіть друге число:"));
        const op = Number(prompt("Оберіть операцію:\n1 - +\n2 - -\n3 - *\n4 - /"));
        switch (op) {
          case 1: console.log(a + b); break;
          case 2: console.log(a - b); break;
          case 3: console.log(a * b); break;
          case 4:
            if (b !== 0) console.log(a / b);
            else console.log("На нуль ділити не можна.");
            break;
          default: console.log("Невідома операція.");
        }
        again = prompt("Продовжити? (y/n)");
      } while (again === "y" || again === "Y");
      break;
    }
    case 3: {
      let menu;
      do {
        menu = Number(prompt("1 - Привітання\n2 - Інформація про програму\n3 - Вихід"));
        switch (menu) {
          case 1: console.log("Привіт!"); break;
          case 2: console.log("Це навчальна програма."); break;
          case 3: console.log("Вихід."); break;
          default: console.log("Невірний пункт меню.");
        }
      } while (menu !== 3);
      break;
    }
    case 4: {
      let password;
      do {
        password = prompt("Введіть пароль:");
      } while (password !== "12345");
      console.log("Доступ дозволено");
      break;
    }
    case 5: {
      const secret = 50;
      let guess;
      let attempts = 0;
      do {
        guess = Number(prompt("Вгадайте число від 1 до 100:"));
        attempts++;
        if (guess < secret) console.log("Потрібно більше.");
        else if (guess > secret) console.log("Потрібно менше.");
      } while (guess !== secret);
      console.log("Вгадали! Кількість спроб:", attempts);
      break;
    }
    default:
      console.log("Невірний номер завдання.");
  }

} else if (choice === 4) {
  const n = Number(prompt("Введіть N:"));

  console.log("Варіант 1 - for:");
  let sumFor = 0;
  for (let i = 1; i <= n; i++) {
    if (i % 3 === 0 && i % 5 === 0) {
      console.log(i);
      sumFor += i;
    }
  }
  console.log("Сума:", sumFor);

  console.log("Варіант 2 - while:");
  let sumWhile = 0;
  let j = 1;
  while (j <= n) {
    if (j % 3 === 0 && j % 5 === 0) {
      console.log(j);
      sumWhile += j;
    }
    j++;
  }
  console.log("Сума:", sumWhile);

  console.log("Варіант 3 - do while:");
  let sumDoWhile = 0;
  let k = 1;
  if (n >= 1) {
    do {
      if (k % 3 === 0 && k % 5 === 0) {
        console.log(k);
        sumDoWhile += k;
      }
      k++;
    } while (k <= n);
  }
  console.log("Сума:", sumDoWhile);

} else {
  console.log("Невірний вибір.");
}
