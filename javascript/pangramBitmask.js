function isPangram(s) {
    let mask = 0;
    for (let ch of s) {
        if (ch >= 'a' && ch <= 'z') {
            mask |= 1 << (ch.charCodeAt(0) - 97);
        } else if (ch >= 'A' && ch <= 'Z') {
            mask |= 1 << (ch.charCodeAt(0) - 65);
        }
    }
    return mask === (1 << 26) - 1;
}

const s = "The quick brown fox jumps over the lazy dog";
console.log(isPangram(s));
