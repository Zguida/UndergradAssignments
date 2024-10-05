.386P
.model flat

.data
	
	answer			dword	?
	value			dword	0
	counter			dword	0
	readBuffer		dword	?


.code
_AToI PROC near

	push	ebp
	mov		ebp, esp
	push	edi
	mov		edi, [ebp+8]
	mov		eax, [ebp+12]

	mov		edx, 0
	mov		ecx, 0
	sub		edi, 2
	mov		counter, edi


	_bufferLoop:
		;grab the first byte of the buffer and place it into edx, sub '0' to give int value, increment buffer address and counter
		movzx	edx, byte ptr [eax]
		sub		edx, '0'
		inc		eax
		inc		ecx
		mov		value, edx 

		;caller Saved Registers
		push	eax
		push	ecx
		push	edx

		;_multiplyTen(counter, value)
		push	value
		push	counter
		call	multiplyTen
		add		answer, eax
		sub		counter, 1

		;Reset stack
		pop		edx
		pop		ecx
		pop		eax

		;compare counter to charsRead-2
		cmp		ecx, edi
		jne		_bufferLoop

		mov		eax, answer
		mov		answer, 0

		mov		esp, ebp
		pop		ebp
		ret		8

_AToI ENDP

.data
.code

multiplyTen PROC near

	_multiplyTen:
		push	ebp
		mov		ebp, esp

		mov		ecx, [ebp+8]
		mov		edx, [ebp+12]
	_start:

		cmp		ecx, 1
		je		_end

		imul	edx, 10
		dec		ecx
		cmp		ecx, 1
		jg		_start

	_end:
		mov		eax, edx
		pop		ebp
		ret		8

multiplyTen ENDP

END
