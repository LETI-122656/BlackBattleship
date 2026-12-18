<?php
session_start();

function vencedor($tabuleiro) {
    $linhas = [
        [0, 1, 2], [3, 4, 5], [6, 7, 8],
        [0, 3, 6], [1, 4, 7], [2, 5, 8],
        [0, 4, 8], [2, 4, 6]
    ];

    foreach ($linhas as $linha) {
        [$a, $b, $c] = $linha;

        if ($tabuleiro[$a] !== '' &&
            $tabuleiro[$a] === $tabuleiro[$b] &&
            $tabuleiro[$b] === $tabuleiro[$c]) {
            return $tabuleiro[$a];
        }
    }

    return null;
}

if (!isset($_SESSION['tabuleiro']) || isset($_POST['reiniciar'])) {
    $_SESSION['tabuleiro'] = array_fill(0, 9, '');
}

$tabuleiro = $_SESSION['tabuleiro'];

if (isset($_POST['jogada']) && !isset($_POST['reiniciar'])) {
    $posicao = filter_var(
        $_POST['jogada'],
        FILTER_VALIDATE_INT,
        ['options' => ['min_range' => 0, 'max_range' => 8]]
    );

    if ($posicao !== false &&
        $tabuleiro[$posicao] === '' &&
        vencedor($tabuleiro) === null) {

        $tabuleiro[$posicao] = 'X';

        if (vencedor($tabuleiro) === null) {
            $livres = array_keys($tabuleiro, '');

            if (count($livres) > 0) {
                $escolha = $livres[array_rand($livres)];
                $tabuleiro[$escolha] = 'O';
            }
        }
    }
}

$_SESSION['tabuleiro'] = $tabuleiro;

$resultado = vencedor($tabuleiro);
$empate = $resultado === null && !in_array('', $tabuleiro, true);
?>

<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Jogo do Galo</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            background-color: #f2f2f2;
            margin-top: 50px;
        }

        .tabuleiro {
            display: grid;
            grid-template-columns: repeat(3, 90px);
            gap: 5px;
            justify-content: center;
            margin: 25px auto;
        }

        .celula {
            width: 90px;
            height: 90px;
            font-size: 35px;
            background-color: white;
            border: 2px solid #333;
            cursor: pointer;
        }

        .celula:disabled {
            cursor: default;
            color: #333;
        }

        .reiniciar {
            padding: 10px 20px;
            font-size: 16px;
            cursor: pointer;
        }
    </style>
</head>

<body>

<h1>Jogo do Galo</h1>
<p>Jogador: X | Computador: O</p>

<?php if ($resultado === 'X'): ?>
    <h2>Ganhaste!</h2>
<?php elseif ($resultado === 'O'): ?>
    <h2>O computador ganhou!</h2>
<?php elseif ($empate): ?>
    <h2>Empate!</h2>
<?php else: ?>
    <h2>Escolhe uma posição</h2>
<?php endif; ?>

<form method="post">
    <div class="tabuleiro">
        <?php foreach ($tabuleiro as $i => $valor): ?>
            <button
                class="celula"
                type="submit"
                name="jogada"
                value="<?= $i ?>"
                <?= $valor !== '' || $resultado !== null || $empate
                    ? 'disabled' : '' ?>
            >
                <?= htmlspecialchars($valor) ?>
            </button>
        <?php endforeach; ?>
    </div>
</form>

<form method="post">
    <button class="reiniciar" type="submit" name="reiniciar">
        Novo jogo
    </button>
</form>

</body>
</html>