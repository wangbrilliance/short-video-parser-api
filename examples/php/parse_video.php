<?php
declare(strict_types=1);

$apiUrl = 'https://api.xiazaitu.com/api/parseVideoUrl';
$shareUrl = $argv[1] ?? '';
$token = getenv('XIAZAITU_API_TOKEN') ?: '';

if ($shareUrl === '') {
    fwrite(STDERR, "Usage: php parse_video.php \"https://v.douyin.com/...\"\n");
    exit(1);
}
if ($token === '') {
    fwrite(STDERR, "Please set the XIAZAITU_API_TOKEN environment variable.\n");
    exit(1);
}

$payload = json_encode(
    ['url' => $shareUrl, 'token' => $token],
    JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES
);

$ch = curl_init($apiUrl);
curl_setopt_array($ch, [
    CURLOPT_POST => true,
    CURLOPT_POSTFIELDS => $payload,
    CURLOPT_RETURNTRANSFER => true,
    CURLOPT_CONNECTTIMEOUT => 10,
    CURLOPT_TIMEOUT => 30,
    CURLOPT_HTTPHEADER => [
        'Content-Type: application/json',
        'Accept: application/json',
    ],
]);

$response = curl_exec($ch);
$curlError = curl_error($ch);
$httpCode = (int) curl_getinfo($ch, CURLINFO_HTTP_CODE);
curl_close($ch);

if ($response === false) {
    fwrite(STDERR, "cURL error: {$curlError}\n");
    exit(1);
}

echo "HTTP status: {$httpCode}\n";
$decoded = json_decode($response, true);

if (!is_array($decoded)) {
    fwrite(STDERR, "API returned invalid JSON:\n{$response}\n");
    exit(1);
}

echo json_encode($decoded, JSON_PRETTY_PRINT | JSON_UNESCAPED_UNICODE | JSON_UNESCAPED_SLASHES), "\n";

if (empty($decoded['success'])) {
    exit(1);
}
