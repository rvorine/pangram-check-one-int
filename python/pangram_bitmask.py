def is_pangram(s: str) -> bool:
    mask = 0
    for ch in s:
        if 'a' <= ch <= 'z':
            mask |= 1 << (ord(ch) - ord('a'))
        elif 'A' <= ch <= 'Z':
            mask |= 1 << (ord(ch) - ord('A'))
    return mask == (1 << 26) - 1


if __name__ == "__main__":
    s = "The quick brown fox jumps over the lazy dog"
    print(is_pangram(s))
